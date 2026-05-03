import socket
import threading
import datetime
from dateutil import parser
from functools import reduce
import time

client_data = {}
lock = threading.Lock()

def handle_client(conn, address):
    print(f"[CONNECTED] {address}")
    while True:
        try:
            data = conn.recv(1024)

            if not data:
                print(f"[DISCONNECTED] {address}")
                break

            time_str = data.decode()
            print(f"[RECEIVED from {address}] {time_str}")

            client_time = parser.parse(time_str)
            diff = datetime.datetime.now() - client_time

            with lock:
                client_data[address] = {
                    "time_difference": diff,
                    "conn": conn
                }

        except Exception as e:
            print(f"[ERROR] {address} -> {e}")
            break

    conn.close()
    with lock:
        if address in client_data:
            del client_data[address]


def accept_clients(server):
    while True:
        conn, addr = server.accept()
        address = f"{addr[0]}:{addr[1]}"

        threading.Thread(
            target=handle_client,
            args=(conn, address),
            daemon=True
        ).start()


def compute_average_diff():
    with lock:
        if not client_data:
            return None

        diffs = [c["time_difference"] for c in client_data.values()]

    total = reduce(lambda x, y: x + y, diffs, datetime.timedelta())
    return total / len(diffs)


def sync_clocks():
    while True:
        time.sleep(5)

        avg_diff = compute_average_diff()

        if avg_diff is None:
            print("[SYNC] No clients connected")
            continue

        print("[SYNC] Sending synchronized time")

        with lock:
            for addr, client in client_data.items():
                try:
                    new_time = datetime.datetime.now() + avg_diff
                    client["conn"].send(str(new_time).encode())
                except Exception as e:
                    print(f"[SEND ERROR] {addr} -> {e}")


def start_server(port=8080):
    server = socket.socket()
    server.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)

    server.bind(("0.0.0.0", port))
    server.listen(10)

    print(f"[STARTED] Server running on port {port}")

    threading.Thread(target=accept_clients, args=(server,), daemon=True).start()
    threading.Thread(target=sync_clocks, daemon=True).start()

    while True:
        time.sleep(1)


if __name__ == "__main__":
    start_server()

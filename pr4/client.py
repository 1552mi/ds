import socket
import threading
import datetime
from dateutil import parser
import time

def send_time(sock):
    while True:
        try:
            current_time = str(datetime.datetime.now())
            sock.send(current_time.encode())
            print("[SENT]", current_time)
            time.sleep(5)
        except Exception as e:
            print("[SEND ERROR]", e)
            break


def receive_time(sock):
    while True:
        try:
            data = sock.recv(1024)

            if not data:
                print("[SERVER CLOSED]")
                break

            sync_time = parser.parse(data.decode())
            print("[SYNCED TIME]", sync_time)

        except Exception as e:
            print("[RECEIVE ERROR]", e)
            break


def start_client(port=8080):
    sock = socket.socket()

    try:
        sock.connect(("127.0.0.1", port))
        print("[CONNECTED TO SERVER]")
    except Exception as e:
        print("[CONNECTION FAILED]", e)
        return

    threading.Thread(target=send_time, args=(sock,), daemon=True).start()
    threading.Thread(target=receive_time, args=(sock,), daemon=True).start()

    while True:
        time.sleep(1)


if __name__ == "__main__":
    start_client()

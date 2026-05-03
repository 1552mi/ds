#include <stdio.h>
#include <omp.h>

int main() {
    int arr[] = {1,2,3,4,5,6,7,8};
    int n = sizeof(arr) / sizeof(arr[0]);
    int total_sum = 0;

    #pragma omp parallel reduction(+:total_sum)
    {
        int id = omp_get_thread_num();
        int total_threads = omp_get_num_threads();

        int chunk = n / total_threads;
        int start = id * chunk;
        int end = (id == total_threads - 1) ? n : start + chunk;

        int local_sum = 0;

        for (int i = start; i < end; i++) {
            local_sum += arr[i];
        }

        printf("Thread %d: Intermediate Sum = %d\n", id, local_sum);

        total_sum += local_sum;
    }

    printf("Final Sum = %d\n", total_sum);
    return 0;
}

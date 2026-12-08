class Solution:
    def minimumBuckets(self, hamsters: str) -> int:
        n = len(hamsters)
        count = 0
        arr = list(hamsters)

        for i in range(n):
            if hamsters[i] == "H":
                if (i - 1 >= 0 and arr[i-1] == "C"):
                    continue
                elif (i + 1 < n and hamsters[i+1] == "."):
                    arr[i+1] = "C"
                    count += 1
                elif (i - 1 >= 0 and hamsters[i-1] == "."):
                    arr[i-1] = "C"
                    count += 1
                else:
                    return -1

        return count
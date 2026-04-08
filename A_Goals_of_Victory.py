T = int(input())
while T:
    n = int(input())
    nums = list(map(int, input().split()))
    s = sum(nums)
    print((-1)*s)
    T = T-1
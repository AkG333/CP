t = int(input())
while t:
    x = list(map(int , input().split()))
    min = x[0]
    y = []
    z = []
    for i in range(1 , len(x)):
        if x[i] < min:
            min = x[i]
        
    for i in range(0 , len(x)):
        if(x[i]==min):
            y.append(x[i])

    if(len(z)==0):
        print(-1)
    else:
        print(len(y) , " " , len(z))
        for i in y:
            print(i , end=" ")
        for i in z:
            print(i , end=" ")
    t = t-1

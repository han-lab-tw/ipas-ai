import csv

with open("drugstore.csv", encoding="UTF-8") as file:
    data = list(csv.reader(file))
    
finalData = []
for row in data:
    if row [2] == "板橋區":   
    
        finalData.append(row)
#print(data)
    
with open("out.csv", "w",encoding="UTF-8", newline="") as out:
    wf = csv.writer(out)
    wf.writerrows(finalData)
    
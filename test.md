# API 测试命令（PowerShell）

启动项目后，在 PowerShell 终端复制以下命令执行。

## 1. 查询全部学生
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students
```

## 2. 按 ID 查询（存在）
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/1
```

## 3. 按 ID 查询（不存在）
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/999
```

## 4. 新增学生
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/add -Method POST -ContentType "application/json" -Body '{"name":"测试","score":88,"email":"test@test.com"}'
```

## 5. 修改学生
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/1 -Method PUT -ContentType "application/json" -Body '{"name":"被改过","score":99,"email":"updated@test.com"}'
```

## 6. 修改不存在的学生
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/999 -Method PUT -ContentType "application/json" -Body '{"name":"不存在","score":99,"email":"nobody@test.com"}'
```

## 7. 删除学生
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/1 -Method DELETE
```

## 8. 删除不存在的学生
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/999 -Method DELETE
```

## 9. 分页查询（第1页，每页3条）
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/students/page?page=1&size=3"
```

## 10. 分页查询（第2页）
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/students/page?page=2&size=3"
```

## 11. 搜索——按姓名
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/students/search?name=张"
```

## 12. 搜索——按分数范围
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/students/search?minScore=60&maxScore=90"
```

## 13. 搜索——组合条件
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/students/search?name=张&minScore=80"
```

## 14. 统计
```powershell
Invoke-RestMethod -Uri http://localhost:8080/students/statistics
```

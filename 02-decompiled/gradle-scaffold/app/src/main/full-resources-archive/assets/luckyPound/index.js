const fs = require('fs');
var dir = fs.readdirSync("./")
dir.forEach((v, i) => {
    if (v.startsWith("level") && v.endsWith("json")) {
        removeFirst3BytesSync(v)
    }
})
function removeFirst3BytesSync(filePath) {
    try {
        // 1. 同步读取文件内容，得到一个Buffer对象
        const data = fs.readFileSync(filePath);

        // 2. 截取从第3个字节（索引3）开始到末尾的所有字节
        var first = data[0]
        var newData = data
        var change = false
        while (first != 123) {
            change = true
            newData = data.slice(3);
            first = newData[0]
        }

        //   3. 将截取后的Buffer同步写回原文件
        if (change) {
            fs.writeFileSync(filePath, newData);
            console.log('成功移除文件前3个字节。',filePath);
        }

    } catch (err) {
        console.error('操作失败：', err);
    }
}
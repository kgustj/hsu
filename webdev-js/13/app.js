const express = require("express");
const bodyParser = require("body-parser");
const mysql = require("mysql2");

const app = express();
const port = 8000;

app.use(bodyParser.urlencoded({ extended: true }));

const db_info = {
    host: "localhost",
    port: "3306",
    user: "root",
    password: "1150",
    database: "webdev",
    dateStrings: true,
};

const conn = mysql.createConnection(db_info);
conn.connect();

app.set("view engine", "ejs");
app.set("views", "./views");

// 메인 화면
app.get("/", (req, res) => {
    return res.render("ejsMain");
});

// 굿즈 전체 목록 (GET)
app.get("/goods", (req, res) => {
    const sql = "SELECT * FROM hwTable ORDER BY goods_no DESC";
    conn.query(sql, (err, result) => {
        if (err) {
            console.log("❌ 쿼리 오류: " + err.message);
            return res.status(500).send("❌ 목록 조회 실패");
        }
        return res.render("list", { data: result });
    });
});

// 굿즈 검색 화면+결과 (GET)
app.get("/goods/search", (req, res) => {
    const { goods } = req.query;
    let sql = "SELECT * FROM hwTable";
    const params = [];

    if (goods) {
        sql += " WHERE goods LIKE ?";
        params.push(`%${goods}%`);
    }
    sql += " ORDER BY goods_no DESC";

    conn.query(sql, params, (err, result) => {
        if (err) {
            console.log("❌ 검색 오류: " + err.message);
            return res.status(500).send("❌ 검색 실패");
        }
        return res.render("search", { data: result, goods: goods || "" });
    });
});

// 굿즈 등록 화면 (GET)
app.get("/goods/new", (req, res) => {
    return res.render("input");
});

// 굿즈 저장 처리 (POST)
app.post("/goods", (req, res) => {
    const { goods, price, quantity } = req.body;
    const sql = "INSERT INTO hwTable (goods, price, quantity) VALUES (?, ?, ?)";
    conn.query(sql, [goods, price, quantity], (err, result) => {
        if (err) {
            console.log("❌ 저장 오류: " + err.message);
            return res.status(500).send("❌ 저장 실패");
        }
        return res.send(`
            <script>
                alert("✅ 저장되었습니다");
                location.href = "/goods";
            </script>
        `);
    });
});

// 굿즈 삭제 처리 (POST)
app.post("/goods/delete/:goods_no", (req, res) => {
    const { goods_no } = req.params;
    const sql = "DELETE FROM hwTable WHERE goods_no = ?";
    conn.query(sql, [goods_no], (err, result) => {
        if (err) {
            console.log("❌ 삭제 오류: " + err.message);
            return res.status(500).send("❌ 삭제 실패");
        }
        return res.send(`
            <script>
                alert("✅ 삭제되었습니다");
                location.href = "/goods";
            </script>
        `);
    });
});

app.listen(port, (err) => {
    if (err) {
        console.log("❌ 서버 시작 오류: " + err.message);
        process.exit(1);
    }
    console.log(`✅ ${port}번 포트에서 대기중...`);
});

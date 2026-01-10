from flask import Flask, render_template, request, jsonify
import pymysql

app = Flask(__name__)

def conectar_bd():
    try:
        return pymysql.connect(
            host = '127.0.0.1',
            port = 3306,
            user = 'root',
            password = '',
            database = 'paginaweb'
    )
    except:
        return pymysql.connect(
            host = '127.0.0.1',
            port = 3306,
            user = 'root',
            database = 'paginaweb'
        )

print('Conexion a base de datos')

@app.route('/')
def index():
    return render_template('index.html')

if __name__ == '__main__':
    app.run(debug=True, port=5000)
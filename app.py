from flask import Flask, render_template, request, jsonify
import pymysql
import hashlib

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


@app.route('/register', methods = ['POST'])
def register():
    data = request.get_json()
    conn = conectar_bd()
    cursor = conn.cursor()
    
    try:
        # Insertar datos
        cursor.execute("""
             INSERT INTO users (names, surnames, document_type, document_number, email, phone, status)
             VALUES (%s, %s, %s, %s,, %s, %s, 'A')
        """, (data['names'], data['surnames'], data['email'], data['phone']))
        
        # user_id = cursor.lastrowid
        return jsonify({'message': 'Usuario registrado exitosamente.'})
        
    except Exception as e:
        return jsonify({'error': str(e)}), 400
    



if __name__ == '__main__':
    app.run(debug=True, port=5000)
# Sistema de Gerenciamento de Cursos Online (SGCO)

Projeto simples em Java utilizando Programação Orientada a Objetos (POO).

## Requisitos

- Java JDK 17 ou superior
- Variável JAVA_HOME configurada
- javac disponível no terminal

Verificar instalação:

```bash
java -version
javac -version
```

---

## Estrutura do Projeto

```text
SGCO/
├── src/
├── dist/
└── README.md
```

- `src` → arquivos `.java`
- `dist` → arquivos compilados `.class`

---

## Compilar Projeto

Windows PowerShell:

```powershell
mkdir dist

javac -d dist src/*.java
```

Linux/macOS:

```bash
mkdir -p dist

javac -d dist src/*.java
```

---

## Executar Projeto

Windows:

```powershell
java -cp dist Main
```

Linux/macOS:

```bash
java -cp dist Main
```

---

## Saída Esperada

```text
Matrícula realizada no curso: Java Orientado a Objetos
Aluno: Gabriel Andrade
Curso: Java Orientado a Objetos
Status: Ativa
Certificado emitido para Gabriel Andrade no curso Java Orientado a Objetos
```
# Install standard java development tools

`sudo apt-get install maven openjdk-7-doc openjdk-7-jdk openjdk-7-source git mysql-server mysql-client`

# Add mysql user
```
CREATE USER 'dbint'@'localhost' IDENTIFIED BY '';
GRANT ALL PRIVILEGES ON *.* TO 'dbint'@'localhost';
````
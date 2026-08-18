#!/bin/bash
# Wait for SQL Server to be ready
echo "Waiting for SQL Server to start..."
for i in {1..50};
do
    /opt/mssql-tools/bin/sqlcmd -S sqlserver -U sa -P $SA_PASSWORD -C -Q "SELECT 1" > /dev/null 2>&1
    if [ $? -eq 0 ]
    then
        echo "SQL Server is ready."
        break
    else
        echo "Not ready yet..."
        sleep 2
    fi
done

echo "Running schema.sql..."
/opt/mssql-tools/bin/sqlcmd -S sqlserver -U sa -P $SA_PASSWORD -C -d master -Q "IF DB_ID('wawalu_db') IS NULL CREATE DATABASE wawalu_db"
/opt/mssql-tools/bin/sqlcmd -S sqlserver -U sa -P $SA_PASSWORD -C -d wawalu_db -i /scripts/schema.sql

echo "Running insert.sql..."
/opt/mssql-tools/bin/sqlcmd -S sqlserver -U sa -P $SA_PASSWORD -C -d wawalu_db -i /scripts/insert.sql

echo "Initialization complete."

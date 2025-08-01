#!/bin/bash
set -e

# Create database if it does not exist
psql -v ON_ERROR_STOP=1 --username "postgres" --dbname "university_cms" <<-EOSQL
    DO \$\$
    BEGIN
        IF NOT EXISTS (SELECT FROM pg_database WHERE datname = 'university_cms') THEN
            CREATE DATABASE university_cms;
        END IF;
    END
    \$\$;
EOSQL

# Create user and grant privileges
psql -v ON_ERROR_STOP=1 --username "postgres" --dbname "university_cms" <<-EOSQL
    CREATE USER postgres WITH ENCRYPTED PASSWORD '12345';
    GRANT ALL PRIVILEGES ON DATABASE university_cms TO postgres;
EOSQL
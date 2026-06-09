#!/bin/bash

# set -exo pipefail

# Check if docker's on.
if ! docker container ls; then
    sudo systemctl start docker
fi

# Remove previous container if it's there.
if docker container ls -a | grep "etf_project"; then
    docker container kill "etf_project" || true
    docker container rm "etf_project"
fi

DB_USER="${POSTGRES_USER:=postgres}"
DB_PASSWORD="${POSTGRES_PASSWORD:=password}"
DB_NAME="${POSTGRES_DB:=etf_project}"
DB_PORT="${POSTGRES_PORT:=5432}"
DB_HOST="${POSTGRES_HOST:=localhost}"

if [[ -z "$SKIP_DOCKER" ]]; then
    sudo docker run --name ${DB_NAME} \
        -e POSTGRES_USER=${DB_USER} \
        -e POSTGRES_PASSWORD=${DB_PASSWORD} \
        -e POSTGRES_DB=${DB_NAME} \
        -p "${DB_PORT}":5432 \
        -d postgres \
        postgres -N 1000
fi

export PGPASSWORD="${DB_PASSWORD}"
until psql -h "${DB_HOST}" -U "${DB_USER}" -p "${DB_PORT}" -d "postgres" -c '\q'; do
    >&2 echo "Postgres is unavailable - sleeping."
    sleep 1
done

echo Setting up DB table...
psql -h "${DB_HOST}" -U "${DB_USER}" -p "${DB_PORT}" -d "${DB_NAME}"  --file ./scripts/db/table_setup.sql &>/dev/null
echo Done.

echo Populating table...
psql -h "${DB_HOST}" -U "${DB_USER}" -p "${DB_PORT}" -d "${DB_NAME}"  --file ./scripts/db/populate_table.sql &>/dev/null
echo Done.

echo Use this command to connect:
echo \"psql -h "${DB_HOST}" -U "${DB_USER}" -p "${DB_PORT}" -d "${DB_NAME}"\"
>&2 echo "Postgres is running on ${DB_PORT}."

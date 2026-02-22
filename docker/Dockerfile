FROM python:3.13.7-trixie AS django_image
# Prevents Python from writing pyc files to disk
ENV PYTHONDONTWRITEBYTECODE=1
# Prevents Python from buffering stdout and stderr
ENV PYTHONUNBUFFERED=1
# install Django and the Postgres client library
# RUN pip install --no-cache-dir Django==5.2.6 "psycopg[binary]==3.2.10"
COPY ./pip_requirements.txt /tmp
RUN pip install --no-cache-dir -r /tmp/pip_requirements.txt
RUN rm /tmp/pip_requirements.txt
EXPOSE 8000

# # docker dev container with Python and Django
# FROM mcr.microsoft.com/devcontainers/python:1-3.12-bullseye AS devcontainer_image
# # Prevents Python from writing pyc files to disk
# ENV PYTHONDONTWRITEBYTECODE=1
# # Prevents Python from buffering stdout and stderr
# ENV PYTHONUNBUFFERED=1
# # install Python requirements
# COPY ./pip_requirements.txt /tmp
# RUN pip install --no-cache-dir -r /tmp/pip_requirements.txt
# RUN rm /tmp/pip_requirements.txt

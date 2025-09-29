FROM ubuntu:latest
LABEL authors="gerson"

ENTRYPOINT ["top", "-b"]
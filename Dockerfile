FROM ubuntu:latest
LABEL authors="broke"

ENTRYPOINT ["top", "-b"]
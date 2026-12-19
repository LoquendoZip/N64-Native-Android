cmake_minimum_required(VERSION 3.22.1)
project(n64native LANGUAGES CXX)

add_library(n64native SHARED
    src/native_bridge.cpp
)

target_compile_features(n64native PRIVATE cxx_std_17)
target_compile_options(n64native PRIVATE -Wall -Wextra)

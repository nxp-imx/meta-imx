LIC_FILES_CHKSUM = "file://LICENSE;md5=3b06e43f2e368eb8663632d529232353"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "https://github.com/google/perfetto/releases/download/v${PV}/perfetto-cpp-sdk-src.zip;name=sdk;subdir=${BPN}-${PV}/sdk"
SRC_URI += "file://0001-fix-ifdef-THREAD_SANITIZER-use-if-instead.patch"
SRCREV_perfetto = "da1d152cff27890903d158fe96751de3aab883cc"
SRC_URI[sdk.sha256sum] = "c6fa3d89aee30f7da39402c9cd178c9f2e344544fda5c2109fd8457e319c3a2f"
PV = "57.2"

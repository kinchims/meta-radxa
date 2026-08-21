SUMMARY = "AIC8800 WiFi Driver"
LICENSE = "LGPL-2.1-only"
LIC_FILES_CHKSUM = "file://LICENSE;md5=1ebbd3e34237af26da5dc08a4e440464"

SRC_URI = " \
git://github.com/kinchims/aic8800.git;branch=main;protocol=https \
"
SRCREV = "df4c783b663eba1956579c681acd5e45f25c671d"
DEPENDS += " virtual/libc"
inherit module 

# EXTRA_OEMAKE:append = " \
# KVER='${KERNEL_VERSION}' \
# MODDESTDIR='${D}/usr/lib/modules/${KERNEL_VERSION}/kernel/net/wireless' \
# "
KERNEL_MODULE_AUTOLOAD += "aic8800"
RPROVIDES:${PN} += "kernel-module-aic8800"
RDEPENDS:${PN}:append = "linux-firmware-aic8800"
# enable-bluetooth

EXTRA_OEMAKE:append = " MODDESTDIR='${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/kernel/net/wireless/aic8800'"

FILES:${PN} += "${nonarch_base_libdir}/modules/${KERNEL_VERSION}/kernel/net/wireless/aic8800/*.ko"

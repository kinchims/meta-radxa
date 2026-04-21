#KERNEL_DEVICETREE += "radxa-zero3-rpi-camera-v2.dtbo radxa-zero3-external-antenna.dtbo"
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI:append = " file://hantro.cfg"
SUMMARY = "Rockchip MPP (Media Process platform)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${S}/LICENSES/MIT;md5=e8f57dd048e186199433be2c41bd3d6d"

SRC_URI = " \
git://github.com/rockchip-linux/mpp.git;branch=develop;protocol=https \
"
SRCREV = "4ed4f7786434ecf7c134ccf9af2d588794003972"
DEPENDS += " virtual/libc"


S = "${WORKDIR}/git"

inherit pkgconfig cmake

EXTRA_OECMAKE = "     \
    -DRKPLATFORM=ON   \
    -DHAVE_DRM=ON     \
"

CFLAGS:append = " -D_LARGEFILE64_SOURCE -D_FILE_OFFSET_BITS=64"

PACKAGES = "${PN}-demos ${PN}-dbg ${PN}-staticdev ${PN}-dev ${PN} ${PN}-vpu"
FILES:${PN}-vpu = "${libdir}/lib*vpu${SOLIBS}"
FILES:${PN} = "${libdir}/lib*mpp${SOLIBS}"
FILES:${PN}-dev = "${libdir}/lib*${SOLIBSDEV} ${includedir} ${libdir}/pkgconfig"
FILES:${PN}-demos = "${bindir}/*"
SECTION:${PN}-dev = "devel"
FILES:${PN}-staticdev = "${libdir}/*.a"
SECTION:${PN}-staticdev = "devel"

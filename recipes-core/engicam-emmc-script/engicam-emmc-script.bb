SUMMARY = "Basic script for emmc programmig for RQSq7 modules"
DESCRIPTION = "This package provides basic script for Engicam RQSq7 modules"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${UNPACKDIR}/copyright;md5=3dd6192d306f582dee7687da3d8748ab"

inherit allarch

SRC_URI = "file://tftp_rqs_sdcard.sh \
	   file://tftp_rqs_boot.sh \
	   file://tftp_rqsdl_kernel.sh \
	   file://tftp_rqsq_kernel.sh \
	   file://tftp_rqs_fs.sh \
	   file://copyright"

S = "${UNPACKDIR}"

do_install () {
	install -d ${D}${bindir}
	install -m 0755 ${UNPACKDIR}/tftp_rqs_sdcard.sh ${D}${bindir}/tftp_rqs_sdcard.sh
	install -m 0755 ${UNPACKDIR}/tftp_rqs_boot.sh ${D}${bindir}/tftp_rqs_boot.sh
	install -m 0755 ${UNPACKDIR}/tftp_rqsdl_kernel.sh ${D}${bindir}/tftp_rqsdl_kernel.sh
	install -m 0755 ${UNPACKDIR}/tftp_rqsq_kernel.sh ${D}${bindir}/tftp_rqsq_kernel.sh
	install -m 0755 ${UNPACKDIR}/tftp_rqs_fs.sh ${D}${bindir}/tftp_rqs_fs.sh
}




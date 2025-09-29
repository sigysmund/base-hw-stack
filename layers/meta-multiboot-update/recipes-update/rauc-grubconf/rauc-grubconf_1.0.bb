# ---------------------------
# FORK of https://github.com/rauc/meta-rauc-community/blob/master/meta-rauc-qemux86/recipes-bsp/grub
# ---------------------------

SUMMARY = "Grub configuration file to use with RAUC"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

include conf/image-uefi.conf

#RPROVIDES:${PN} += "virtual-grub-bootconf"

S = "${WORKDIR}/sources-unpack"

SRC_URI += " \
    file://grub.cfg \
    file://grubenv \
    "

inherit deploy

do_install() {
        install -d ${D}${EFI_FILES_PATH}
        install -m 644 ${S}/grub.cfg ${D}${EFI_FILES_PATH}/grub.cfg
}

FILES:${PN} += "${EFI_FILES_PATH}"

do_deploy() {
	install -m 644 ${S}/grub.cfg ${DEPLOYDIR}
	install -m 644 ${S}/grubenv ${DEPLOYDIR}
    # Patch root device
    sed -i -e "s/{DEVICE_TYPE}/${STORAGE_TYPE}/g" ${DEPLOYDIR}/grub.cfg
}

addtask deploy after do_install before do_build

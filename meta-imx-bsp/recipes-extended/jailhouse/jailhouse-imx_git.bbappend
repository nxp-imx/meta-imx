FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "file://0001-Revert-driver-sysfs-Update-bin_attribute-version-che.patch"
SRC_URI:remove = "file://0001-YOCIMX-9281-1-Fix-gcc15-errors.patch \
                  file://0002-YOCIMX-9281-2-hypervisor-arm64-fix-strh-usage.patch"
SRCBRANCH = "lf-6.18.54_2.2.0"
SRCREV = "6b9354c008523071a34669ddab26bcd061234877" 

PV = "2023.03+git${SRCPV}"

# Rebuild against the current kernel; resolve kernel-module version-hash conflict
do_compile[depends] += "virtual/kernel:do_shared_workdir"

FILES:${PN}-bash-completion = "${datadir}/bash-completion/completions/jailhouse"

ERROR_QA:remove = "buildpaths"
WARN_QA:append = " buildpaths"

INSANE_SKIP:${PN}:remove = "ldflags"
ERROR_QA:remove = "ldflags"
WARN_QA:append = " ldflags"

# TEMPORARY (drop once meta-freescale PR #2650 follow-up lands): the base
# recipe's broad "^kernel-module-.*" makes jailhouse-imx a provider for every
# kernel-module-* virtual, pulling it into unrelated recipes' task graphs.
# Scope it to jailhouse's own module. Locale split is empty, so overriding it
# is harmless.
PACKAGES_DYNAMIC = "^kernel-module-jailhouse.*"

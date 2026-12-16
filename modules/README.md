# Kernel module lists

Stock NOS 5.0 module lists, in the layout AOSPA reads from the staged
kernel (`KERNEL_PREBUILT_DIR`, device/qcom/sun-kernel by default; see
device/qcom/common/dlkm/kernel-platform.mk):

- `vendor_ramdisk/modules.load`: first stage (vendor_boot), 122 modules
- `vendor_ramdisk/modules.load.recovery`: recovery, 344 modules
- `vendor_dlkm/modules.load`: second stage, 574 modules
- `*/modules.blocklist`: identical for both stages, as on stock
- `system_dlkm/modules.load`: empty on stock; GKI modules load as
  dependencies of the vendor lists

When staging the kernel, copy these next to the built `.ko` files. Every
listed module must exist there, so drop entries the 6.18 build doesn't
produce and add new ones it needs.

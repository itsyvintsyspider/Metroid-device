#!/usr/bin/env -S PYTHONPATH=../../../tools/extract-utils python3
#
# SPDX-FileCopyrightText: Afnaan Shifau
# SPDX-License-Identifier: Apache-2.0
#

from extract_utils.fixups_blob import blob_fixups_user_type
from extract_utils.fixups_lib import lib_fixups, lib_fixups_user_type
from extract_utils.main import ExtractUtils, ExtractUtilsModule

# Shared Qualcomm prebuilts to import from vendor/qcom/common. Fill in
# once the AOSPA sun tree is synced and the matching namespaces are known.
namespace_imports = []

# Stock QTI interface libraries whose names clash with source modules that
# Soong cannot replace: the source installs to another partition, or this
# calcite tree froze the same version against a newer AOSP import than
# stock was built with. Ship the stock copies as <name>-stock and point
# every vendor blob that needs one at it.
libs_stock_qti_interfaces = (
    'vendor.display.config@2.0',
    'vendor.qti.hardware.camera.aon-V2-ndk',
    'vendor.qti.hardware.camera.offlinecamera-V2-ndk',
    'vendor.qti.hardware.display.aiqe-V2-ndk',
    'vendor.qti.hardware.display.composer3-V1-ndk',
    'vendor.qti.hardware.display.config-V12-ndk',
    'vendor.qti.hardware.display.demura-V1-ndk',
    'vendor.qti.hardware.display.mapper@3.0',
    'vendor.qti.hardware.display.mapper@4.0',
    'vendor.qti.hardware.display.mapperextensions@1.0',
    'vendor.qti.hardware.display.mapperextensions@1.1',
    'vendor.qti.hardware.display.mapperextensions@1.2',
    'vendor.qti.hardware.display.mapperextensions@1.3',
)


def lib_fixup_stock_suffix(lib: str, partition: str, *args, **kwargs):
    return f'{lib}-stock' if partition in ['odm', 'vendor'] else lib


lib_fixups: lib_fixups_user_type = {
    **lib_fixups,
    libs_stock_qti_interfaces: lib_fixup_stock_suffix,
}

# Blob patches. Add entries only for breakage seen against the AOSPA
# build, each with a comment naming the symbol or dependency it fixes.
blob_fixups: blob_fixups_user_type = {}

module = ExtractUtilsModule(
    'Metroid',
    'nothing',
    blob_fixups=blob_fixups,
    lib_fixups=lib_fixups,
    namespace_imports=namespace_imports,
)

if __name__ == '__main__':
    utils = ExtractUtils.device(module)
    utils.run()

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

lib_fixups: lib_fixups_user_type = {
    **lib_fixups,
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

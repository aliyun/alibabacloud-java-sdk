// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class DownloadControlHintConfig extends TeaModel {
    @NameInMap("BlockTextEn")
    public DownloadControlHintText blockTextEn;

    @NameInMap("BlockTextZh")
    public DownloadControlHintText blockTextZh;

    public static DownloadControlHintConfig build(java.util.Map<String, ?> map) throws Exception {
        DownloadControlHintConfig self = new DownloadControlHintConfig();
        return TeaModel.build(map, self);
    }

    public DownloadControlHintConfig setBlockTextEn(DownloadControlHintText blockTextEn) {
        this.blockTextEn = blockTextEn;
        return this;
    }
    public DownloadControlHintText getBlockTextEn() {
        return this.blockTextEn;
    }

    public DownloadControlHintConfig setBlockTextZh(DownloadControlHintText blockTextZh) {
        this.blockTextZh = blockTextZh;
        return this;
    }
    public DownloadControlHintText getBlockTextZh() {
        return this.blockTextZh;
    }

}

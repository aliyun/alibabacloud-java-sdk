// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DownloadBindDevicesTemplateRequest extends TeaModel {
    /**
     * <p>The main business type.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    public static DownloadBindDevicesTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        DownloadBindDevicesTemplateRequest self = new DownloadBindDevicesTemplateRequest();
        return TeaModel.build(map, self);
    }

    public DownloadBindDevicesTemplateRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

}

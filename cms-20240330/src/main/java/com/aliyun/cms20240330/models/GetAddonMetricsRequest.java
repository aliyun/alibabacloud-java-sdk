// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAddonMetricsRequest extends TeaModel {
    /**
     * <p>The locale. Default value: zh. Valid values: zh, en.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("aliyunLang")
    public String aliyunLang;

    /**
     * <p>The environment.</p>
     * 
     * <strong>example:</strong>
     * <p>CS</p>
     */
    @NameInMap("environmentType")
    public String environmentType;

    /**
     * <p>The component version.</p>
     * 
     * <strong>example:</strong>
     * <p>0.1.1</p>
     */
    @NameInMap("version")
    public String version;

    public static GetAddonMetricsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAddonMetricsRequest self = new GetAddonMetricsRequest();
        return TeaModel.build(map, self);
    }

    public GetAddonMetricsRequest setAliyunLang(String aliyunLang) {
        this.aliyunLang = aliyunLang;
        return this;
    }
    public String getAliyunLang() {
        return this.aliyunLang;
    }

    public GetAddonMetricsRequest setEnvironmentType(String environmentType) {
        this.environmentType = environmentType;
        return this;
    }
    public String getEnvironmentType() {
        return this.environmentType;
    }

    public GetAddonMetricsRequest setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

}

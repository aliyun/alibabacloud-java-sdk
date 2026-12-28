// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAddonAlertTemplatesRequest extends TeaModel {
    /**
     * <p>The version of the add-on.</p>
     * 
     * <strong>example:</strong>
     * <p>1.2.29</p>
     */
    @NameInMap("addonVersion")
    public String addonVersion;

    /**
     * <p>The language. Default value: zh. Valid values: zh, en.</p>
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
     * <p>Cloud</p>
     */
    @NameInMap("environmentType")
    public String environmentType;

    public static GetAddonAlertTemplatesRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAddonAlertTemplatesRequest self = new GetAddonAlertTemplatesRequest();
        return TeaModel.build(map, self);
    }

    public GetAddonAlertTemplatesRequest setAddonVersion(String addonVersion) {
        this.addonVersion = addonVersion;
        return this;
    }
    public String getAddonVersion() {
        return this.addonVersion;
    }

    public GetAddonAlertTemplatesRequest setAliyunLang(String aliyunLang) {
        this.aliyunLang = aliyunLang;
        return this;
    }
    public String getAliyunLang() {
        return this.aliyunLang;
    }

    public GetAddonAlertTemplatesRequest setEnvironmentType(String environmentType) {
        this.environmentType = environmentType;
        return this;
    }
    public String getEnvironmentType() {
        return this.environmentType;
    }

}

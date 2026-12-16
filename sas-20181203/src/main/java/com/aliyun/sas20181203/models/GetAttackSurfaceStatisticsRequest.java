// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackSurfaceStatisticsRequest extends TeaModel {
    /**
     * <p>Specifies the language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The list of statistical scenarios.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Scene")
    public java.util.List<String> scene;

    public static GetAttackSurfaceStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAttackSurfaceStatisticsRequest self = new GetAttackSurfaceStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public GetAttackSurfaceStatisticsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public GetAttackSurfaceStatisticsRequest setScene(java.util.List<String> scene) {
        this.scene = scene;
        return this;
    }
    public java.util.List<String> getScene() {
        return this.scene;
    }

}

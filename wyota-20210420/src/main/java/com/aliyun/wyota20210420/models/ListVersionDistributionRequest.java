// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class ListVersionDistributionRequest extends TeaModel {
    /**
     * <p>The endpoint type. Valid values: 1: hardware endpoint. 2: software endpoint. 3: secure browser plug-in. 4: GuestOS application. 5: DingTalk Wuying plug-in. 6: cloud application component. 7: Cloud Hub. 8: H5.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ClientType")
    public Integer clientType;

    /**
     * <p>Specifies whether the endpoint is managed. Valid values: true: The endpoint is managed. false: The endpoint is not managed. If you do not specify this parameter, all endpoints are queried.</p>
     */
    @NameInMap("InManage")
    public Boolean inManage;

    /**
     * <p>The business type. Default value: enterprise.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise</p>
     */
    @NameInMap("MainBizType")
    public String mainBizType;

    /**
     * <p>The endpoint model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AS05-2DCXG</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The version type. Valid values: SYS: system version. APP: application version.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SYS</p>
     */
    @NameInMap("VersionType")
    public String versionType;

    public static ListVersionDistributionRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVersionDistributionRequest self = new ListVersionDistributionRequest();
        return TeaModel.build(map, self);
    }

    public ListVersionDistributionRequest setClientType(Integer clientType) {
        this.clientType = clientType;
        return this;
    }
    public Integer getClientType() {
        return this.clientType;
    }

    public ListVersionDistributionRequest setInManage(Boolean inManage) {
        this.inManage = inManage;
        return this;
    }
    public Boolean getInManage() {
        return this.inManage;
    }

    public ListVersionDistributionRequest setMainBizType(String mainBizType) {
        this.mainBizType = mainBizType;
        return this;
    }
    public String getMainBizType() {
        return this.mainBizType;
    }

    public ListVersionDistributionRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public ListVersionDistributionRequest setVersionType(String versionType) {
        this.versionType = versionType;
        return this;
    }
    public String getVersionType() {
        return this.versionType;
    }

}

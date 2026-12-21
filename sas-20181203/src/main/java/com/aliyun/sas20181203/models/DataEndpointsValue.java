// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DataEndpointsValue extends TeaModel {
    /**
     * <p>The shared public network access endpoint domain name, which is used to call the service API of the management center over the Internet.</p>
     * 
     * <strong>example:</strong>
     * <p>tds.cn-hangzhou.aliyuncs.com</p>
     */
    @NameInMap("ShareEndpoint")
    public String shareEndpoint;

    /**
     * <p>The VPC internal network access endpoint domain name, which is used to call the service API of the management center from the VPC internal network. This endpoint is paired with the ShareEndpoint.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-endpoint.example.com</p>
     */
    @NameInMap("VpcEndpoint")
    public String vpcEndpoint;

    public static DataEndpointsValue build(java.util.Map<String, ?> map) throws Exception {
        DataEndpointsValue self = new DataEndpointsValue();
        return TeaModel.build(map, self);
    }

    public DataEndpointsValue setShareEndpoint(String shareEndpoint) {
        this.shareEndpoint = shareEndpoint;
        return this;
    }
    public String getShareEndpoint() {
        return this.shareEndpoint;
    }

    public DataEndpointsValue setVpcEndpoint(String vpcEndpoint) {
        this.vpcEndpoint = vpcEndpoint;
        return this;
    }
    public String getVpcEndpoint() {
        return this.vpcEndpoint;
    }

}

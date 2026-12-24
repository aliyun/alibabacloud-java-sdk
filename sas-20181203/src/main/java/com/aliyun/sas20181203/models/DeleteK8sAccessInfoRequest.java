// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteK8sAccessInfoRequest extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AliyunYundunGatewayApiName")
    @Deprecated
    public String aliyunYundunGatewayApiName;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AliyunYundunGatewayPopName")
    @Deprecated
    public String aliyunYundunGatewayPopName;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AliyunYundunGatewayProjectName")
    @Deprecated
    public String aliyunYundunGatewayProjectName;

    /**
     * <p>The cluster ID. To delete a multi-cloud installation, you must provide both the folder ClusterId and the record Id. If this parameter is omitted, the legacy self-managed path is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>cf3824769c85441b4bf3****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The default value generated when connecting to Kubernetes. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2623602.html">GenerateK8sAccessInfo</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Id")
    public Long id;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteK8sAccessInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteK8sAccessInfoRequest self = new DeleteK8sAccessInfoRequest();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public DeleteK8sAccessInfoRequest setAliyunYundunGatewayApiName(String aliyunYundunGatewayApiName) {
        this.aliyunYundunGatewayApiName = aliyunYundunGatewayApiName;
        return this;
    }
    public String getAliyunYundunGatewayApiName() {
        return this.aliyunYundunGatewayApiName;
    }

    @Deprecated
    public DeleteK8sAccessInfoRequest setAliyunYundunGatewayPopName(String aliyunYundunGatewayPopName) {
        this.aliyunYundunGatewayPopName = aliyunYundunGatewayPopName;
        return this;
    }
    public String getAliyunYundunGatewayPopName() {
        return this.aliyunYundunGatewayPopName;
    }

    @Deprecated
    public DeleteK8sAccessInfoRequest setAliyunYundunGatewayProjectName(String aliyunYundunGatewayProjectName) {
        this.aliyunYundunGatewayProjectName = aliyunYundunGatewayProjectName;
        return this;
    }
    public String getAliyunYundunGatewayProjectName() {
        return this.aliyunYundunGatewayProjectName;
    }

    public DeleteK8sAccessInfoRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public DeleteK8sAccessInfoRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public DeleteK8sAccessInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

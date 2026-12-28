// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListK8sAccessInfoRequest extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>deprecated</p>
     */
    @NameInMap("AliyunYundunGatewayApiName")
    @Deprecated
    public String aliyunYundunGatewayApiName;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>deprecated</p>
     */
    @NameInMap("AliyunYundunGatewayPopName")
    @Deprecated
    public String aliyunYundunGatewayPopName;

    /**
     * <p><strong>[Deprecated]</strong> This parameter is deprecated and can be ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>deprecated</p>
     */
    @NameInMap("AliyunYundunGatewayProjectName")
    @Deprecated
    public String aliyunYundunGatewayProjectName;

    /**
     * <p>Optional. If you specify this parameter, the system queries only the independent installation records for the current multi-cloud lifecycle under the trusted tenant.</p>
     * 
     * <strong>example:</strong>
     * <p>cf3824769c85441b4bf3****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The language of the request and response. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListK8sAccessInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        ListK8sAccessInfoRequest self = new ListK8sAccessInfoRequest();
        return TeaModel.build(map, self);
    }

    @Deprecated
    public ListK8sAccessInfoRequest setAliyunYundunGatewayApiName(String aliyunYundunGatewayApiName) {
        this.aliyunYundunGatewayApiName = aliyunYundunGatewayApiName;
        return this;
    }
    public String getAliyunYundunGatewayApiName() {
        return this.aliyunYundunGatewayApiName;
    }

    @Deprecated
    public ListK8sAccessInfoRequest setAliyunYundunGatewayPopName(String aliyunYundunGatewayPopName) {
        this.aliyunYundunGatewayPopName = aliyunYundunGatewayPopName;
        return this;
    }
    public String getAliyunYundunGatewayPopName() {
        return this.aliyunYundunGatewayPopName;
    }

    @Deprecated
    public ListK8sAccessInfoRequest setAliyunYundunGatewayProjectName(String aliyunYundunGatewayProjectName) {
        this.aliyunYundunGatewayProjectName = aliyunYundunGatewayProjectName;
        return this;
    }
    public String getAliyunYundunGatewayProjectName() {
        return this.aliyunYundunGatewayProjectName;
    }

    public ListK8sAccessInfoRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ListK8sAccessInfoRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListK8sAccessInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

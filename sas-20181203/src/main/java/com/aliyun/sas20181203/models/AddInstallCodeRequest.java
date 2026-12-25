// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddInstallCodeRequest extends TeaModel {
    /**
     * <p>The expiration time of the installation verification code. The value is a 13-digit timestamp. The installation verification code can be used only within the validity period. Expired installation verification codes cannot be used.</p>
     * 
     * <strong>example:</strong>
     * <p>1680257463853</p>
     */
    @NameInMap("ExpiredDate")
    public Long expiredDate;

    /**
     * <p>The ID of the group to which the asset is to be bound. You can call the <a href="~~DescribeAllGroups~~">DescribeAllGroups</a> operation to query the group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8076980</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    /**
     * <p>Specifies whether to create an image. Default value: <strong>false</strong>. Valid values:</p>
     * <ul>
     * <li><p><strong>false</strong>: no</p>
     * </li>
     * <li><p><strong>true</strong>: yes</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("OnlyImage")
    public Boolean onlyImage;

    /**
     * <p>The operating system of the instance. Default value: <strong>linux</strong>. Valid values:</p>
     * <ul>
     * <li><p><strong>linux</strong>: Linux</p>
     * </li>
     * <li><p><strong>windows</strong>: Windows</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>linux</p>
     */
    @NameInMap("Os")
    public String os;

    /**
     * <p>The ID of the PrivateLink endpoint.</p>
     * 
     * <strong>example:</strong>
     * <p>72845</p>
     */
    @NameInMap("PrivateLinkId")
    public Long privateLinkId;

    /**
     * <p>The name of the proxy cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>proxy_test</p>
     */
    @NameInMap("ProxyCluster")
    public String proxyCluster;

    /**
     * <p>The ID of the member accounts in the resource folder. The member account is an Alibaba Cloud account. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query the parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The name of the service provider for the asset. Default value: <strong>ALIYUN</strong>. You can call the <a href="~~DescribeVendorList~~">DescribeVendorList</a> operation to query the provider name.</p>
     * 
     * <strong>example:</strong>
     * <p>ALIYUN</p>
     */
    @NameInMap("VendorName")
    public String vendorName;

    public static AddInstallCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        AddInstallCodeRequest self = new AddInstallCodeRequest();
        return TeaModel.build(map, self);
    }

    public AddInstallCodeRequest setExpiredDate(Long expiredDate) {
        this.expiredDate = expiredDate;
        return this;
    }
    public Long getExpiredDate() {
        return this.expiredDate;
    }

    public AddInstallCodeRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

    public AddInstallCodeRequest setOnlyImage(Boolean onlyImage) {
        this.onlyImage = onlyImage;
        return this;
    }
    public Boolean getOnlyImage() {
        return this.onlyImage;
    }

    public AddInstallCodeRequest setOs(String os) {
        this.os = os;
        return this;
    }
    public String getOs() {
        return this.os;
    }

    public AddInstallCodeRequest setPrivateLinkId(Long privateLinkId) {
        this.privateLinkId = privateLinkId;
        return this;
    }
    public Long getPrivateLinkId() {
        return this.privateLinkId;
    }

    public AddInstallCodeRequest setProxyCluster(String proxyCluster) {
        this.proxyCluster = proxyCluster;
        return this;
    }
    public String getProxyCluster() {
        return this.proxyCluster;
    }

    public AddInstallCodeRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public AddInstallCodeRequest setVendorName(String vendorName) {
        this.vendorName = vendorName;
        return this;
    }
    public String getVendorName() {
        return this.vendorName;
    }

}

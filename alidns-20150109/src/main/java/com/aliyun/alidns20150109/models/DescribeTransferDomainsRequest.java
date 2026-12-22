// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeTransferDomainsRequest extends TeaModel {
    /**
     * <p>The domain name. Specify a domain name to query its transfer records.</p>
     * 
     * <strong>example:</strong>
     * <p>example.top</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The ID of the source account. Specify this parameter to view the list of domain names transferred from the specified account to the current account.</p>
     * 
     * <strong>example:</strong>
     * <p>1*******</p>
     */
    @NameInMap("FromUserId")
    public Long fromUserId;

    /**
     * <p>The language of the request and response. Valid values:</p>
     * <ul>
     * <li>zh: Chinese.</li>
     * <li>en: English.
     * Default value: zh.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of the current page. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The Settings for the number of entries per page during paging in a paged query. Maximum value: 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The ID of the destination account. Specify this parameter to view the list of domain names transferred from the current account to the specified account.</p>
     * 
     * <strong>example:</strong>
     * <p>1*******</p>
     */
    @NameInMap("TargetUserId")
    public Long targetUserId;

    /**
     * <p>The transfer type. Valid values:</p>
     * <ul>
     * <li>IN: domain names transferred to the current account.</li>
     * <li>OUT: domain names transferred from the current account.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>IN</p>
     */
    @NameInMap("TransferType")
    public String transferType;

    public static DescribeTransferDomainsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeTransferDomainsRequest self = new DescribeTransferDomainsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeTransferDomainsRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeTransferDomainsRequest setFromUserId(Long fromUserId) {
        this.fromUserId = fromUserId;
        return this;
    }
    public Long getFromUserId() {
        return this.fromUserId;
    }

    public DescribeTransferDomainsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeTransferDomainsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribeTransferDomainsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribeTransferDomainsRequest setTargetUserId(Long targetUserId) {
        this.targetUserId = targetUserId;
        return this;
    }
    public Long getTargetUserId() {
        return this.targetUserId;
    }

    public DescribeTransferDomainsRequest setTransferType(String transferType) {
        this.transferType = transferType;
        return this;
    }
    public String getTransferType() {
        return this.transferType;
    }

}

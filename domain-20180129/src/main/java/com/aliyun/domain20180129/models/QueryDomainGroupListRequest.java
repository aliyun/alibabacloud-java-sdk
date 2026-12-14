// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class QueryDomainGroupListRequest extends TeaModel {
    /**
     * <p>The custom name of the domain name group.</p>
     * 
     * <strong>example:</strong>
     * <p>Default group</p>
     */
    @NameInMap("DomainGroupName")
    public String domainGroupName;

    /**
     * <p>The language of the error message returned by the API. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * <p>Default value: <strong>en</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The sort order of domain name groups. A value of ASC specifies ascending order, and other values specify descending order.</p>
     * 
     * <strong>example:</strong>
     * <p>ASC</p>
     */
    @NameInMap("OrderByType")
    public String orderByType;

    /**
     * <p>The field by which to sort domain name groups. A value of groupName sorts by group name, updateTime sorts by update time, and other values sort by creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>groupName</p>
     */
    @NameInMap("OrderKeyType")
    public String orderKeyType;

    /**
     * <p>Specifies whether to display domain name groups that are being deleted. Valid values:</p>
     * <ul>
     * <li><strong>false</strong>: No.</li>
     * <li><strong>true</strong>: Yes.</li>
     * </ul>
     * <p>Default value: <strong>false</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ShowDeletingGroup")
    public Boolean showDeletingGroup;

    /**
     * <p>The IP address of the client. You can set this parameter to <strong>127.0.0.1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("UserClientIp")
    public String userClientIp;

    public static QueryDomainGroupListRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryDomainGroupListRequest self = new QueryDomainGroupListRequest();
        return TeaModel.build(map, self);
    }

    public QueryDomainGroupListRequest setDomainGroupName(String domainGroupName) {
        this.domainGroupName = domainGroupName;
        return this;
    }
    public String getDomainGroupName() {
        return this.domainGroupName;
    }

    public QueryDomainGroupListRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public QueryDomainGroupListRequest setOrderByType(String orderByType) {
        this.orderByType = orderByType;
        return this;
    }
    public String getOrderByType() {
        return this.orderByType;
    }

    public QueryDomainGroupListRequest setOrderKeyType(String orderKeyType) {
        this.orderKeyType = orderKeyType;
        return this;
    }
    public String getOrderKeyType() {
        return this.orderKeyType;
    }

    public QueryDomainGroupListRequest setShowDeletingGroup(Boolean showDeletingGroup) {
        this.showDeletingGroup = showDeletingGroup;
        return this;
    }
    public Boolean getShowDeletingGroup() {
        return this.showDeletingGroup;
    }

    public QueryDomainGroupListRequest setUserClientIp(String userClientIp) {
        this.userClientIp = userClientIp;
        return this;
    }
    public String getUserClientIp() {
        return this.userClientIp;
    }

}

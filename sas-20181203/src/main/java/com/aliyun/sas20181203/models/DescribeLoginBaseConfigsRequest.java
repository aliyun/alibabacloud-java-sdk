// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeLoginBaseConfigsRequest extends TeaModel {
    /**
     * <p>The page number of the page to return. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The Settings for the number of logon configurations to return on each page during paging in a paged query. Default value: <strong>5</strong>, which indicates that 5 logon configurations are displayed on each page.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts in the Resource Directory folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The selection mode of the assets to which the policy applies. This parameter is in JSON format and contains the following fields:</p>
     * <ul>
     * <li><strong>Target</strong>: the UUID of the server to add or remove, or the ID of the server group to which the server belongs.</li>
     * </ul>
     * <blockquote>
     * <p>If the targetType parameter is set to uuid, set this parameter to the UUID of the server. If the targetType parameter is set to groupId, set this parameter to the ID of the server group. If the targetType parameter is set to global, set this parameter to a hyphen (-).</p>
     * </blockquote>
     * <ul>
     * <li><strong>targetType</strong>: the selection mode of the assets to which the policy applies. Valid values:<ul>
     * <li><strong>uuid</strong>: Queries by server.</li>
     * <li><strong>groupId</strong>: Queries by server group.</li>
     * <li><strong>global</strong>: Queries all servers.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[ {&quot;target&quot;: &quot;inet-7c676676-06fa-442e-90fb-b802e5d6****&quot;, &quot;targetType&quot;: &quot;uuid&quot; } ]</p>
     */
    @NameInMap("Target")
    public String target;

    /**
     * <p>The type of the logon configuration to query. Valid values:</p>
     * <ul>
     * <li><strong>login_common_location</strong>: Common logon location.</li>
     * <li><strong>login_common_ip</strong>: Common logon IP address.</li>
     * <li><strong>login_common_time</strong>: Common logon time.</li>
     * <li><strong>login_common_account</strong>: Common logon account.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login_common_location</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeLoginBaseConfigsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeLoginBaseConfigsRequest self = new DescribeLoginBaseConfigsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeLoginBaseConfigsRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeLoginBaseConfigsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeLoginBaseConfigsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeLoginBaseConfigsRequest setTarget(String target) {
        this.target = target;
        return this;
    }
    public String getTarget() {
        return this.target;
    }

    public DescribeLoginBaseConfigsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}

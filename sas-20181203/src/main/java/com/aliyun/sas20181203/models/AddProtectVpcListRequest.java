// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class AddProtectVpcListRequest extends TeaModel {
    /**
     * <p>The list of VPC-connected instance IDs to add.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeVpcList~~">DescribeVpcList</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;vpc-bp1vnpgotyzay6p5i****&quot;,&quot;vpc-bp1vnpgotyzay6p5i****&quot;]</p>
     */
    @NameInMap("AddVpcInstanceIdList")
    public String addVpcInstanceIdList;

    /**
     * <p>The list of VPC-connected instance IDs to delete.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeVpcList~~">DescribeVpcList</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[&quot;vpc-bp1vnpgotyzay6p5i****&quot;,&quot;vpc-bp1vnpgotyzay6p5i****&quot;]</p>
     */
    @NameInMap("DelVpcInstanceIdList")
    public String delVpcInstanceIdList;

    /**
     * <p>The ID of the member account in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static AddProtectVpcListRequest build(java.util.Map<String, ?> map) throws Exception {
        AddProtectVpcListRequest self = new AddProtectVpcListRequest();
        return TeaModel.build(map, self);
    }

    public AddProtectVpcListRequest setAddVpcInstanceIdList(String addVpcInstanceIdList) {
        this.addVpcInstanceIdList = addVpcInstanceIdList;
        return this;
    }
    public String getAddVpcInstanceIdList() {
        return this.addVpcInstanceIdList;
    }

    public AddProtectVpcListRequest setDelVpcInstanceIdList(String delVpcInstanceIdList) {
        this.delVpcInstanceIdList = delVpcInstanceIdList;
        return this;
    }
    public String getDelVpcInstanceIdList() {
        return this.delVpcInstanceIdList;
    }

    public AddProtectVpcListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

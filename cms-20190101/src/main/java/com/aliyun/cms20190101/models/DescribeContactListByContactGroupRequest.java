// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeContactListByContactGroupRequest extends TeaModel {
    /**
     * <p>The name of the alert contact group. Specify the name of an existing alert contact group within the current account. You can call the <a href="https://www.alibabacloud.com/help/en/cms/cloudmonitor-1-0/developer-reference/api-cms-2019-01-01-describecontactgrouplist">DescribeContactGroupList</a> operation to query alert contact groups.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CloudMonitor</p>
     */
    @NameInMap("ContactGroupName")
    public String contactGroupName;

    @NameInMap("RegionId")
    public String regionId;

    public static DescribeContactListByContactGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeContactListByContactGroupRequest self = new DescribeContactListByContactGroupRequest();
        return TeaModel.build(map, self);
    }

    public DescribeContactListByContactGroupRequest setContactGroupName(String contactGroupName) {
        this.contactGroupName = contactGroupName;
        return this;
    }
    public String getContactGroupName() {
        return this.contactGroupName;
    }

    public DescribeContactListByContactGroupRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

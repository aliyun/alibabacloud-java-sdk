// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribePropertyCountRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The fingerprint type. Separate multiple values with commas. Valid values:</p>
     * <ul>
     * <li><strong>port</strong>: Port.</li>
     * <li><strong>process</strong>: Process.</li>
     * <li><strong>software</strong>: Software.</li>
     * <li><strong>user</strong>: Account.</li>
     * <li><strong>cron</strong>: Scheduled task.</li>
     * <li><strong>sca</strong>: Middleware.</li>
     * <li><strong>web</strong>: Website.</li>
     * <li><strong>database</strong>: Database.</li>
     * <li><strong>lkm</strong>: Kernel module.</li>
     * <li><strong>autorun</strong>: Startup item.</li>
     * <li><strong>web_server</strong>: Web service.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>port,process</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The UUIDs of the assets to query. Separate multiple UUIDs with commas.</p>
     * 
     * <strong>example:</strong>
     * <p>9658314a-7609-4426-afc4-2c924072****,
     * 9658314a-7609-4426-afc4-2c924072****</p>
     */
    @NameInMap("UuidList")
    public String uuidList;

    public static DescribePropertyCountRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePropertyCountRequest self = new DescribePropertyCountRequest();
        return TeaModel.build(map, self);
    }

    public DescribePropertyCountRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribePropertyCountRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public DescribePropertyCountRequest setUuidList(String uuidList) {
        this.uuidList = uuidList;
        return this;
    }
    public String getUuidList() {
        return this.uuidList;
    }

}

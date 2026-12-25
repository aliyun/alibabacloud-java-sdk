// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class OperateAxgGroupRequest extends TeaModel {
    /**
     * <p>The ID of the G group in AXG, which is the GID.</p>
     * <p>You can view the GID by using one of the following methods:</p>
     * <ul>
     * <li>To view the GID, log on to the Phone Number Privacy Protection console, go to the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page, filter for <strong>AXG Private Number</strong>, and then click <strong>G Number Group Management</strong> to view the GIDs of all G number groups.</li>
     * <li>If the G number group was created by calling the <a href="https://help.aliyun.com/document_detail/110250.html">CreateAxgGroup</a> operation, the <strong>GroupID</strong> response parameter of the operation is the <strong>GroupID</strong> request parameter here.</li>
     * </ul>
     * <blockquote>
     * <p>A G number group must contain at least one phone number.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>200001234****</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    /**
     * <p>The phone numbers to be operated on.</p>
     * <p>Separate multiple phone numbers with commas (,). You can specify up to 200 phone numbers at a time.</p>
     * <blockquote>
     * <ul>
     * <li>If you set the <strong>OperateType</strong> parameter to <strong>addNumbers</strong>, the phone numbers specified by the <strong>Numbers</strong> parameter are <strong>added</strong> to the G number group.</li>
     * <li>If you set the <strong>OperateType</strong> parameter to <strong>deleteNumbers</strong>, the phone numbers specified by the <strong>Numbers</strong> parameter are <strong>deleted</strong> from the G number group.</li>
     * <li>If you set the <strong>OperateType</strong> parameter to <strong>overwriteNumbers</strong>, the existing phone numbers in the G number group are <strong>fully replaced</strong> with the phone numbers specified by the <strong>Numbers</strong> parameter.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1390000****,1380000****</p>
     */
    @NameInMap("Numbers")
    public String numbers;

    /**
     * <p>The type of operation to perform on the G number group. Valid values:</p>
     * <ul>
     * <li><strong>addNumbers</strong>: adds phone numbers.</li>
     * <li><strong>deleteNumbers</strong>: deletes phone numbers.</li>
     * <li><strong>overwriteNumbers</strong>: fully replaces phone numbers. All existing phone numbers in the G number group are deleted and new phone numbers are added.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>You can add up to 200 phone numbers at a time.</li>
     * <li>When you fully replace phone numbers, the G number group can contain a maximum of 200 existing phone numbers.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>addNumbers</p>
     */
    @NameInMap("OperateType")
    public String operateType;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The key of the number pool.</p>
     * <p>You can obtain the <strong>number pool key</strong> on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number Privacy Protection console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>FC10000012345****</p>
     */
    @NameInMap("PoolKey")
    public String poolKey;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static OperateAxgGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        OperateAxgGroupRequest self = new OperateAxgGroupRequest();
        return TeaModel.build(map, self);
    }

    public OperateAxgGroupRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

    public OperateAxgGroupRequest setNumbers(String numbers) {
        this.numbers = numbers;
        return this;
    }
    public String getNumbers() {
        return this.numbers;
    }

    public OperateAxgGroupRequest setOperateType(String operateType) {
        this.operateType = operateType;
        return this;
    }
    public String getOperateType() {
        return this.operateType;
    }

    public OperateAxgGroupRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public OperateAxgGroupRequest setPoolKey(String poolKey) {
        this.poolKey = poolKey;
        return this;
    }
    public String getPoolKey() {
        return this.poolKey;
    }

    public OperateAxgGroupRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public OperateAxgGroupRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}

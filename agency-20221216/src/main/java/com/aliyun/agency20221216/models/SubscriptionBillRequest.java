// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20221216.models;

import com.aliyun.tea.*;

public class SubscriptionBillRequest extends TeaModel {
    /**
     * <p>The starting month for pushing bills.
     * Format: yyyy-MM.</p>
     * <p>After the subscription succeeds, the system automatically pushes the data from the starting billing cycle to the current time. A maximum of six months of recent data (including the current month) can be pushed. If the period exceeds six months, the subscription is invalid.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2022-10</p>
     */
    @NameInMap("BeginBillingCycle")
    public String beginBillingCycle;

    /**
     * <p>The format of the bill file. Valid values:</p>
     * <ul>
     * <li>csv</li>
     * <li>parquet</li>
     * </ul>
     * <p>If you subscribe to multiple file types, use different buckets for the subscriptions to prevent files from being overwritten.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>csv</p>
     */
    @NameInMap("BillFormat")
    public String billFormat;

    /**
     * <p>The UID of the account to which the OSS bucket for storing the files belongs.</p>
     * <p>If the subscription is made by a partner and the files need to be pushed to the OSS bucket of a subordinate partner account, this account must be the subordinate partner account of the partner account, and the <a href="https://ram.console.aliyun.com/?spm=api-workbench.API%20Document.0.0.68c71e0fhmTSJp#/role/authorize?request=%7B%22Requests%22:%20%7B%22request1%22:%20%7B%22RoleName%22:%20%22AliyunConsumeDump2OSSRole%22,%20%22TemplateId%22:%20%22Dump2OSSRole%22%7D%7D,%20%22ReturnUrl%22:%20%22https:%2F%2Fusercenter2.aliyun.com%22,%20%22Service%22:%20%22Consume%22%7D">AliyunConsumeDump2OSSRole</a> permission must be granted to the subordinate partner account. </p>
     * <p>If the subscription is made by a partner and the files are pushed to the OSS bucket of the partner account, the <a href="https://ram.console.aliyun.com/?spm=api-workbench.API%20Document.0.0.68c71e0fhmTSJp#/role/authorize?request=%7B%22Requests%22:%20%7B%22request1%22:%20%7B%22RoleName%22:%20%22AliyunConsumeDump2OSSRole%22,%20%22TemplateId%22:%20%22Dump2OSSRole%22%7D%7D,%20%22ReturnUrl%22:%20%22https:%2F%2Fusercenter2.aliyun.com%22,%20%22Service%22:%20%22Consume%22%7D">AliyunConsumeDump2OSSRole</a> permission must be granted to the partner account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5569414254138836</p>
     */
    @NameInMap("BucketOwnerId")
    public Long bucketOwnerId;

    /**
     * <p>The name of the OSS bucket that stores the bills.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bill-bucket</p>
     */
    @NameInMap("SubscribeBucket")
    public String subscribeBucket;

    /**
     * <p>The threshold for the number of bill data rows in a single file. If the number of rows exceeds this threshold, the data is automatically split into multiple files. The naming convention for the split files is <code>uid_billType_billCycle_SquenceNo_fileNo</code>.</p>
     * <p>If the file names are identical except for the fileNo parameter, the files are considered to be of the same billing cycle and the same type, and are multiple files generated due to splitting.</p>
     * 
     * <strong>example:</strong>
     * <p>100000</p>
     */
    @NameInMap("SubscribeSegmentSize")
    public Integer subscribeSegmentSize;

    /**
     * <p>The subscription type. Valid values: </p>
     * <ul>
     * <li>EndUserInstanceDaily: customer instance daily bill.</li>
     * <li>EndUserlnstanceMonthly: customer instance monthly bill.</li>
     * <li>PartnerInstanceDaily: partner instance daily bill.</li>
     * <li>PartnerInstanceMonthly: partner instance monthly bill.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PartnerInstanceMonthly</p>
     */
    @NameInMap("SubscribeType")
    public String subscribeType;

    public static SubscriptionBillRequest build(java.util.Map<String, ?> map) throws Exception {
        SubscriptionBillRequest self = new SubscriptionBillRequest();
        return TeaModel.build(map, self);
    }

    public SubscriptionBillRequest setBeginBillingCycle(String beginBillingCycle) {
        this.beginBillingCycle = beginBillingCycle;
        return this;
    }
    public String getBeginBillingCycle() {
        return this.beginBillingCycle;
    }

    public SubscriptionBillRequest setBillFormat(String billFormat) {
        this.billFormat = billFormat;
        return this;
    }
    public String getBillFormat() {
        return this.billFormat;
    }

    public SubscriptionBillRequest setBucketOwnerId(Long bucketOwnerId) {
        this.bucketOwnerId = bucketOwnerId;
        return this;
    }
    public Long getBucketOwnerId() {
        return this.bucketOwnerId;
    }

    public SubscriptionBillRequest setSubscribeBucket(String subscribeBucket) {
        this.subscribeBucket = subscribeBucket;
        return this;
    }
    public String getSubscribeBucket() {
        return this.subscribeBucket;
    }

    public SubscriptionBillRequest setSubscribeSegmentSize(Integer subscribeSegmentSize) {
        this.subscribeSegmentSize = subscribeSegmentSize;
        return this;
    }
    public Integer getSubscribeSegmentSize() {
        return this.subscribeSegmentSize;
    }

    public SubscriptionBillRequest setSubscribeType(String subscribeType) {
        this.subscribeType = subscribeType;
        return this;
    }
    public String getSubscribeType() {
        return this.subscribeType;
    }

}

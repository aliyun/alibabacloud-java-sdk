// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasAttachRecordsResponseBody extends TeaModel {
    /**
     * <p>The list of RASP probe access records, which can include host or SAE application access records.</p>
     */
    @NameInMap("AccessList")
    public java.util.List<DescribeSasAttachRecordsResponseBodyAccessList> accessList;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DF0B5683-6BD3-5FDC-AC67-774F8414DF0A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of access records. When SAE records are involved, the filtering and merging rules for the list and count are not completely consistent. This value is not guaranteed to be equal to the total number of records counted according to the list rules.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeSasAttachRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasAttachRecordsResponseBody self = new DescribeSasAttachRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSasAttachRecordsResponseBody setAccessList(java.util.List<DescribeSasAttachRecordsResponseBodyAccessList> accessList) {
        this.accessList = accessList;
        return this;
    }
    public java.util.List<DescribeSasAttachRecordsResponseBodyAccessList> getAccessList() {
        return this.accessList;
    }

    public DescribeSasAttachRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSasAttachRecordsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeSasAttachRecordsResponseBodyAccessList extends TeaModel {
        /**
         * <p>The total number of accessed assets.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        @NameInMap("AllAttachNum")
        public Long allAttachNum;

        /**
         * <p>The type of the accessed asset. Valid values:</p>
         * <ul>
         * <li>host: Host.</li>
         * <li>sae: SAE application.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>host</p>
         */
        @NameInMap("AssetType")
        public String assetType;

        /**
         * <p>The region ID of the accessed asset.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("AttachRegionId")
        public String attachRegionId;

        /**
         * <p>The accessed state of the RASP probe. Valid values:</p>
         * <ul>
         * <li>0: All accessed.</li>
         * <li>1: Partially accessed.</li>
         * <li>2: Access failed.</li>
         * <li>3: Accessing.</li>
         * <li>4: Not accessed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AttachState")
        public Long attachState;

        /**
         * <p>The RASP probe access switch. Valid values:</p>
         * <ul>
         * <li>ON: Enabled.</li>
         * <li>OFF: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ON</p>
         */
        @NameInMap("AttachSwitch")
        public String attachSwitch;

        /**
         * <p>The RASP probe installation message.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("InstallMsg")
        public String installMsg;

        /**
         * <p>The RASP probe installation status. Valid values:</p>
         * <ul>
         * <li>0: Installation succeeded.</li>
         * <li>1: Installing.</li>
         * <li>2: Installation failed.</li>
         * <li>3: Installation timed out.</li>
         * <li>4: Uninstallation succeeded.</li>
         * <li>5: Uninstalling.</li>
         * <li>6: Uninstallation failed.</li>
         * <li>7: Uninstallation timed out.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InstallState")
        public Long installState;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs-arm</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The public IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>158.162.6.9</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The private IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>120.0.0.1</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The number of successfully accessed assets.</p>
         * 
         * <strong>example:</strong>
         * <p>998</p>
         */
        @NameInMap("SuccessAttachNum")
        public Long successAttachNum;

        /**
         * <p>The target ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        /**
         * <p>The name of the vendor to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ALIYUN</p>
         */
        @NameInMap("VendorName")
        public String vendorName;

        public static DescribeSasAttachRecordsResponseBodyAccessList build(java.util.Map<String, ?> map) throws Exception {
            DescribeSasAttachRecordsResponseBodyAccessList self = new DescribeSasAttachRecordsResponseBodyAccessList();
            return TeaModel.build(map, self);
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setAllAttachNum(Long allAttachNum) {
            this.allAttachNum = allAttachNum;
            return this;
        }
        public Long getAllAttachNum() {
            return this.allAttachNum;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setAssetType(String assetType) {
            this.assetType = assetType;
            return this;
        }
        public String getAssetType() {
            return this.assetType;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setAttachRegionId(String attachRegionId) {
            this.attachRegionId = attachRegionId;
            return this;
        }
        public String getAttachRegionId() {
            return this.attachRegionId;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setAttachState(Long attachState) {
            this.attachState = attachState;
            return this;
        }
        public Long getAttachState() {
            return this.attachState;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setAttachSwitch(String attachSwitch) {
            this.attachSwitch = attachSwitch;
            return this;
        }
        public String getAttachSwitch() {
            return this.attachSwitch;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setInstallMsg(String installMsg) {
            this.installMsg = installMsg;
            return this;
        }
        public String getInstallMsg() {
            return this.installMsg;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setInstallState(Long installState) {
            this.installState = installState;
            return this;
        }
        public Long getInstallState() {
            return this.installState;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setInternetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }
        public String getInternetIp() {
            return this.internetIp;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setIntranetIp(String intranetIp) {
            this.intranetIp = intranetIp;
            return this;
        }
        public String getIntranetIp() {
            return this.intranetIp;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setSuccessAttachNum(Long successAttachNum) {
            this.successAttachNum = successAttachNum;
            return this;
        }
        public Long getSuccessAttachNum() {
            return this.successAttachNum;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

        public DescribeSasAttachRecordsResponseBodyAccessList setVendorName(String vendorName) {
            this.vendorName = vendorName;
            return this;
        }
        public String getVendorName() {
            return this.vendorName;
        }

    }

}

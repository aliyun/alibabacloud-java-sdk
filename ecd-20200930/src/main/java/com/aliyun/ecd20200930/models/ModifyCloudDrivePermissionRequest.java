// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ModifyCloudDrivePermissionRequest extends TeaModel {
    /**
     * <p>The ID of the enterprise cloud disk.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou+cds-60911*****</p>
     */
    @NameInMap("CdsId")
    public String cdsId;

    /**
     * <p>The IDs of the terminal users who have only download permissions. These users can only download files from the enterprise cloud disk to on-premises devices and cannot upload files from on-premises devices to the enterprise cloud disk.</p>
     */
    @NameInMap("DownloadEndUserIds")
    public java.util.List<String> downloadEndUserIds;

    /**
     * <p>The IDs of the terminal users who have both upload and download permissions. These users can download files from the enterprise cloud disk to on-premises devices and upload files from on-premises devices to the enterprise cloud disk.</p>
     */
    @NameInMap("DownloadUploadEndUserIds")
    public java.util.List<String> downloadUploadEndUserIds;

    /**
     * <p>The IDs of the terminal users who have neither upload nor download permissions. These users cannot download files from the enterprise cloud disk to on-premises devices or upload files from on-premises devices to the enterprise cloud disk.</p>
     */
    @NameInMap("NoDownloadNoUploadEndUserIds")
    public java.util.List<String> noDownloadNoUploadEndUserIds;

    /**
     * <p>The region ID. You can call the <a href="https://help.aliyun.com/document_detail/196646.html">DescribeRegions</a> operation to query the regions supported by Elastic Desktop Service.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ModifyCloudDrivePermissionRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyCloudDrivePermissionRequest self = new ModifyCloudDrivePermissionRequest();
        return TeaModel.build(map, self);
    }

    public ModifyCloudDrivePermissionRequest setCdsId(String cdsId) {
        this.cdsId = cdsId;
        return this;
    }
    public String getCdsId() {
        return this.cdsId;
    }

    public ModifyCloudDrivePermissionRequest setDownloadEndUserIds(java.util.List<String> downloadEndUserIds) {
        this.downloadEndUserIds = downloadEndUserIds;
        return this;
    }
    public java.util.List<String> getDownloadEndUserIds() {
        return this.downloadEndUserIds;
    }

    public ModifyCloudDrivePermissionRequest setDownloadUploadEndUserIds(java.util.List<String> downloadUploadEndUserIds) {
        this.downloadUploadEndUserIds = downloadUploadEndUserIds;
        return this;
    }
    public java.util.List<String> getDownloadUploadEndUserIds() {
        return this.downloadUploadEndUserIds;
    }

    public ModifyCloudDrivePermissionRequest setNoDownloadNoUploadEndUserIds(java.util.List<String> noDownloadNoUploadEndUserIds) {
        this.noDownloadNoUploadEndUserIds = noDownloadNoUploadEndUserIds;
        return this;
    }
    public java.util.List<String> getNoDownloadNoUploadEndUserIds() {
        return this.noDownloadNoUploadEndUserIds;
    }

    public ModifyCloudDrivePermissionRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

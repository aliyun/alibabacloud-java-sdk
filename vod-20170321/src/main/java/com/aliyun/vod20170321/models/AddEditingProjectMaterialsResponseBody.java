// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vod20170321.models;

import com.aliyun.tea.*;

public class AddEditingProjectMaterialsResponseBody extends TeaModel {
    /**
     * <p>The list of media assets.</p>
     */
    @NameInMap("MaterialList")
    public java.util.List<AddEditingProjectMaterialsResponseBodyMaterialList> materialList;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>85237CDA-0B54-5CED-BA10-A8A71AA13C1A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static AddEditingProjectMaterialsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddEditingProjectMaterialsResponseBody self = new AddEditingProjectMaterialsResponseBody();
        return TeaModel.build(map, self);
    }

    public AddEditingProjectMaterialsResponseBody setMaterialList(java.util.List<AddEditingProjectMaterialsResponseBodyMaterialList> materialList) {
        this.materialList = materialList;
        return this;
    }
    public java.util.List<AddEditingProjectMaterialsResponseBodyMaterialList> getMaterialList() {
        return this.materialList;
    }

    public AddEditingProjectMaterialsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class AddEditingProjectMaterialsResponseBodyMaterialList extends TeaModel {
        /**
         * <p>The category ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1000487543</p>
         */
        @NameInMap("CateId")
        public Integer cateId;

        /**
         * <p>The name of the media asset category.</p>
         * 
         * <strong>example:</strong>
         * <p>Category 1</p>
         */
        @NameInMap("CateName")
        public String cateName;

        /**
         * <p>The URL of the media asset thumbnail.</p>
         */
        @NameInMap("CoverURL")
        public String coverURL;

        /**
         * <p>The time when the media asset was created. The time follows the <i>yyyy-mm-dd</i>T<i>hh:mm:ss</i>Z format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-10-02T08:26Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234751840694470</p>
         */
        @NameInMap("CustomerId")
        public Long customerId;

        /**
         * <p>The description of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>Media asset description</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The duration of the media asset. Unit: seconds. The value is accurate to four decimal places.</p>
         * 
         * <strong>example:</strong>
         * <p>3690.2332</p>
         */
        @NameInMap("Duration")
        public Float duration;

        /**
         * <p>The ID of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>85befc4118b84c6723e53b80b1****</p>
         */
        @NameInMap("MaterialId")
        public String materialId;

        /**
         * <p>The type of the media asset. Valid values:</p>
         * <ul>
         * <li><strong>video</strong>: video.</li>
         * <li><strong>audio</strong>: audio-only.</li>
         * <li><strong>image</strong>: image.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>video</p>
         */
        @NameInMap("MaterialType")
        public String materialType;

        /**
         * <p>The time when the media asset was updated. The time follows the <i>yyyy-mm-dd</i>T<i>hh:mm:ss</i>Z format. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-11-25T07:28:34Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>The file size.</p>
         * 
         * <strong>example:</strong>
         * <p>1682694</p>
         */
        @NameInMap("Size")
        public Long size;

        /**
         * <p>The URLs of the media asset snapshots.</p>
         */
        @NameInMap("Snapshots")
        public java.util.List<String> snapshots;

        /**
         * <p>The sprite configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;pad&quot;:&quot;1&quot;,&quot;color&quot;:&quot;kqpde&quot;,&quot;num&quot;:&quot;74&quot;,&quot;tm&quot;:&quot;21&quot;,&quot;mgin&quot;:&quot;9&quot;,&quot;lines&quot;:&quot;91&quot;,&quot;cols&quot;:&quot;95&quot;,&quot;wd&quot;:&quot;904&quot;,&quot;hg&quot;:&quot;57&quot;}</p>
         */
        @NameInMap("SpriteConfig")
        public String spriteConfig;

        /**
         * <p>The URLs of the media asset sprites.</p>
         */
        @NameInMap("Sprites")
        public java.util.List<String> sprites;

        /**
         * <p>The status of the media asset. Valid values:</p>
         * <ul>
         * <li><strong>Normal</strong>: Normal.</li>
         * <li><strong>Uploading</strong>: Uploading.</li>
         * <li><strong>UploadFail</strong>: Upload failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The tags of the media asset. Separate multiple tags with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>tag1,tag2</p>
         */
        @NameInMap("Tags")
        public String tags;

        /**
         * <p>The title of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Title")
        public String title;

        public static AddEditingProjectMaterialsResponseBodyMaterialList build(java.util.Map<String, ?> map) throws Exception {
            AddEditingProjectMaterialsResponseBodyMaterialList self = new AddEditingProjectMaterialsResponseBodyMaterialList();
            return TeaModel.build(map, self);
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setCateId(Integer cateId) {
            this.cateId = cateId;
            return this;
        }
        public Integer getCateId() {
            return this.cateId;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setCateName(String cateName) {
            this.cateName = cateName;
            return this;
        }
        public String getCateName() {
            return this.cateName;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setCoverURL(String coverURL) {
            this.coverURL = coverURL;
            return this;
        }
        public String getCoverURL() {
            return this.coverURL;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setCustomerId(Long customerId) {
            this.customerId = customerId;
            return this;
        }
        public Long getCustomerId() {
            return this.customerId;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setDuration(Float duration) {
            this.duration = duration;
            return this;
        }
        public Float getDuration() {
            return this.duration;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setMaterialId(String materialId) {
            this.materialId = materialId;
            return this;
        }
        public String getMaterialId() {
            return this.materialId;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setMaterialType(String materialType) {
            this.materialType = materialType;
            return this;
        }
        public String getMaterialType() {
            return this.materialType;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setSnapshots(java.util.List<String> snapshots) {
            this.snapshots = snapshots;
            return this;
        }
        public java.util.List<String> getSnapshots() {
            return this.snapshots;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setSpriteConfig(String spriteConfig) {
            this.spriteConfig = spriteConfig;
            return this;
        }
        public String getSpriteConfig() {
            return this.spriteConfig;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setSprites(java.util.List<String> sprites) {
            this.sprites = sprites;
            return this;
        }
        public java.util.List<String> getSprites() {
            return this.sprites;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setTags(String tags) {
            this.tags = tags;
            return this;
        }
        public String getTags() {
            return this.tags;
        }

        public AddEditingProjectMaterialsResponseBodyMaterialList setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}

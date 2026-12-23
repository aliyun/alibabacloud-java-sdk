// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CreateCustomizedStoryRequest extends TeaModel {
    /**
     * <p>The cover of the story. You can specify an image as the cover for the custom story.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Cover")
    public CreateCustomizedStoryRequestCover cover;

    /**
     * <p>The custom labels. These labels mark user-defined information for the story and can be used for retrieval.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;MyStoryLabel&quot;: &quot;HolidayStory&quot;
     * }</p>
     */
    @NameInMap("CustomLabels")
    public java.util.Map<String, ?> customLabels;

    /**
     * <p>The name of the dataset. For more information about how to obtain the name, see <a href="https://help.aliyun.com/document_detail/478160.html">Create a dataset</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dataset001</p>
     */
    @NameInMap("DatasetName")
    public String datasetName;

    /**
     * <p>The list of files for the custom story. Each custom story supports up to 100 files.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Files")
    public java.util.List<CreateCustomizedStoryRequestFiles> files;

    /**
     * <p>The name of the project. For more information about how to obtain the name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>immtest</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The name of the story.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>name1</p>
     */
    @NameInMap("StoryName")
    public String storyName;

    /**
     * <p>The subtype of the story. Specifies the subtype of the album story to generate. For type descriptions and valid values, see <a href="https://help.aliyun.com/document_detail/2743998.html">Story types and subtypes</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Solo</p>
     */
    @NameInMap("StorySubType")
    public String storySubType;

    /**
     * <p>The type of the story. Specifies the type of the album story to generate. For type descriptions and valid values, see <a href="https://help.aliyun.com/document_detail/2743998.html">Story types and subtypes</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PeopleMemory</p>
     */
    @NameInMap("StoryType")
    public String storyType;

    public static CreateCustomizedStoryRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCustomizedStoryRequest self = new CreateCustomizedStoryRequest();
        return TeaModel.build(map, self);
    }

    public CreateCustomizedStoryRequest setCover(CreateCustomizedStoryRequestCover cover) {
        this.cover = cover;
        return this;
    }
    public CreateCustomizedStoryRequestCover getCover() {
        return this.cover;
    }

    public CreateCustomizedStoryRequest setCustomLabels(java.util.Map<String, ?> customLabels) {
        this.customLabels = customLabels;
        return this;
    }
    public java.util.Map<String, ?> getCustomLabels() {
        return this.customLabels;
    }

    public CreateCustomizedStoryRequest setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }
    public String getDatasetName() {
        return this.datasetName;
    }

    public CreateCustomizedStoryRequest setFiles(java.util.List<CreateCustomizedStoryRequestFiles> files) {
        this.files = files;
        return this;
    }
    public java.util.List<CreateCustomizedStoryRequestFiles> getFiles() {
        return this.files;
    }

    public CreateCustomizedStoryRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateCustomizedStoryRequest setStoryName(String storyName) {
        this.storyName = storyName;
        return this;
    }
    public String getStoryName() {
        return this.storyName;
    }

    public CreateCustomizedStoryRequest setStorySubType(String storySubType) {
        this.storySubType = storySubType;
        return this;
    }
    public String getStorySubType() {
        return this.storySubType;
    }

    public CreateCustomizedStoryRequest setStoryType(String storyType) {
        this.storyType = storyType;
        return this;
    }
    public String getStoryType() {
        return this.storyType;
    }

    public static class CreateCustomizedStoryRequestCover extends TeaModel {
        /**
         * <p>The URI of the cover image for the story.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://test-bucket/test-object.jpg</p>
         */
        @NameInMap("URI")
        public String URI;

        public static CreateCustomizedStoryRequestCover build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomizedStoryRequestCover self = new CreateCustomizedStoryRequestCover();
            return TeaModel.build(map, self);
        }

        public CreateCustomizedStoryRequestCover setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

    }

    public static class CreateCustomizedStoryRequestFiles extends TeaModel {
        /**
         * <p>The URI of a file in the story.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[
         *       {
         *             &quot;URI&quot;: &quot;oss://test-bucket/test-object_1.jpg&quot;
         *       },
         * {
         *             &quot;URI&quot;: &quot;oss://test-bucket/test-object_2.jpg&quot;
         *       }
         * ]</p>
         */
        @NameInMap("URI")
        public String URI;

        public static CreateCustomizedStoryRequestFiles build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomizedStoryRequestFiles self = new CreateCustomizedStoryRequestFiles();
            return TeaModel.build(map, self);
        }

        public CreateCustomizedStoryRequestFiles setURI(String URI) {
            this.URI = URI;
            return this;
        }
        public String getURI() {
            return this.URI;
        }

    }

}

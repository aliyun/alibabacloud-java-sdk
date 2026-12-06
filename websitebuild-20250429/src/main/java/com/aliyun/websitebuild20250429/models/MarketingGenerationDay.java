// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class MarketingGenerationDay extends TeaModel {
    /**
     * <p>The number of article generation tasks on the day.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("ArticleTasks")
    public Long articleTasks;

    /**
     * <p>The statistical date. Format: yyyy-MM-dd.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-26</p>
     */
    @NameInMap("Date")
    public String date;

    /**
     * <p>The number of image generation tasks on the day.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("ImageTasks")
    public Long imageTasks;

    /**
     * <p>The number of video generation tasks on the day.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("VideoTasks")
    public Long videoTasks;

    public static MarketingGenerationDay build(java.util.Map<String, ?> map) throws Exception {
        MarketingGenerationDay self = new MarketingGenerationDay();
        return TeaModel.build(map, self);
    }

    public MarketingGenerationDay setArticleTasks(Long articleTasks) {
        this.articleTasks = articleTasks;
        return this;
    }
    public Long getArticleTasks() {
        return this.articleTasks;
    }

    public MarketingGenerationDay setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

    public MarketingGenerationDay setImageTasks(Long imageTasks) {
        this.imageTasks = imageTasks;
        return this;
    }
    public Long getImageTasks() {
        return this.imageTasks;
    }

    public MarketingGenerationDay setVideoTasks(Long videoTasks) {
        this.videoTasks = videoTasks;
        return this;
    }
    public Long getVideoTasks() {
        return this.videoTasks;
    }

}

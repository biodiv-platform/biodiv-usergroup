/** */
package com.strandls.userGroup.pojo;

import java.util.List;

/**
 * @author Abhishek Rudra
 */
public class GroupHomePageData {

	private Boolean showGallery;
	private Boolean showStats;
	private Boolean showRecentObservation;
	private Boolean showGridMap;
	private Boolean showPartners;
	private Boolean showDesc;
	private Boolean showGbifOccurrences;
	private String description;
	private Stats stats;
	private List<GroupGallerySlider> gallerySlider;
	private List<GroupGalleryConfig> miniGallery;

	/**
	 *
	 */
	public GroupHomePageData() {
		super();
	}

	/**
	 * @param showGallery
	 * @param showStats
	 * @param showRecentObservation
	 * @param showGridMap
	 * @param showPartners
	 * @param showDesc
	 * @param showGbifOccurrences
	 * @param description
	 * @param stats
	 * @param groupedBySliderId
	 */
	public GroupHomePageData(Boolean showGallery, Boolean showStats, Boolean showRecentObservation, Boolean showGridMap,
			Boolean showPartners, Boolean showDesc, Boolean showGbifOccurrences, String description, Stats stats,
			List<GroupGallerySlider> gallerySlider, List<GroupGalleryConfig> miniGallery) {
		super();
		this.showGallery = showGallery;
		this.showStats = showStats;
		this.showRecentObservation = showRecentObservation;
		this.showGridMap = showGridMap;
		this.showPartners = showPartners;
		this.showDesc = showDesc;
		this.showGbifOccurrences = showGbifOccurrences;
		this.description = description;
		this.stats = stats;
		this.gallerySlider = gallerySlider;
		this.miniGallery = miniGallery;
	}

	public Boolean getShowGallery() {
		return showGallery;
	}

	public void setShowGallery(Boolean showGallery) {
		this.showGallery = showGallery;
	}

	public Boolean getShowStats() {
		return showStats;
	}

	public void setShowStats(Boolean showStats) {
		this.showStats = showStats;
	}

	public Boolean getShowRecentObservation() {
		return showRecentObservation;
	}

	public void setShowRecentObservation(Boolean showRecentObservation) {
		this.showRecentObservation = showRecentObservation;
	}

	public Boolean getShowGridMap() {
		return showGridMap;
	}

	public void setShowGridMap(Boolean showGridMap) {
		this.showGridMap = showGridMap;
	}

	public Boolean getShowGbifOccurrences() {
		return showGbifOccurrences;
	}

	public void setShowGbifOccurrences(Boolean showGbifOccurrences) {
		this.showGbifOccurrences = showGbifOccurrences;
	}

	public Boolean getShowPartners() {
		return showPartners;
	}

	public void setShowPartners(Boolean showPartners) {
		this.showPartners = showPartners;
	}

	public Boolean getShowDesc() {
		return showDesc;
	}

	public void setShowDesc(Boolean showDesc) {
		this.showDesc = showDesc;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Stats getStats() {
		return stats;
	}

	public void setStats(Stats stats) {
		this.stats = stats;
	}

	public List<GroupGallerySlider> getGallerySlider() {
		return gallerySlider;
	}

	public void setGallerySlider(List<GroupGallerySlider> gallerySlider) {
		this.gallerySlider = gallerySlider;
	}

	public List<GroupGalleryConfig> getMiniGallery() {
		return miniGallery;
	}

	public void setMiniGallery(List<GroupGalleryConfig> miniGallery) {
		this.miniGallery = miniGallery;
	}

}

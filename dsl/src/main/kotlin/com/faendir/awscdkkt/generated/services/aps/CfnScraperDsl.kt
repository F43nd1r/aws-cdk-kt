package com.faendir.awscdkkt.generated.services.aps

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.aps.CfnScraper
import software.amazon.awscdk.services.aps.CfnScraperProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnScraper(
  id: String,
  props: CfnScraperProps,
  initializer: @AwsCdkDsl CfnScraper.() -> Unit = {},
): CfnScraper = CfnScraper(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnScraper(id: String, initializer: @AwsCdkDsl CfnScraper.Builder.() -> Unit = {}): CfnScraper = CfnScraper.Builder.create(this, id).apply(initializer).build()

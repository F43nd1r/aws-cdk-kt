package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.CfnCrawler
import software.amazon.awscdk.services.glue.CfnCrawlerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCrawler(
  id: String,
  props: CfnCrawlerProps,
  initializer: @AwsCdkDsl CfnCrawler.() -> Unit = {},
): CfnCrawler = CfnCrawler(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCrawler(id: String, initializer: @AwsCdkDsl CfnCrawler.Builder.() -> Unit = {}): CfnCrawler = CfnCrawler.Builder.create(this, id).apply(initializer).build()

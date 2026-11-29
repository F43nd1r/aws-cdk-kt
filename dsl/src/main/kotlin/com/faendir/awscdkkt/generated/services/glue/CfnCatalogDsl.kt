package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.CfnCatalog
import software.amazon.awscdk.services.glue.CfnCatalogProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCatalog(
  id: String,
  props: CfnCatalogProps,
  initializer: @AwsCdkDsl CfnCatalog.() -> Unit = {},
): CfnCatalog = CfnCatalog(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCatalog(id: String, initializer: @AwsCdkDsl CfnCatalog.Builder.() -> Unit = {}): CfnCatalog = CfnCatalog.Builder.create(this, id).apply(initializer).build()

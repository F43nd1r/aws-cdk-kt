package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.Catalog
import software.amazon.awscdk.services.glue.CatalogProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.catalog(
  id: String,
  props: CatalogProps,
  initializer: @AwsCdkDsl Catalog.() -> Unit = {},
): Catalog = Catalog(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCatalog(id: String, initializer: @AwsCdkDsl Catalog.Builder.() -> Unit = {}): Catalog = Catalog.Builder.create(this, id).apply(initializer).build()

output "service_id" {
  description = "Identificador del servicio en Render"
  value       = render_web_service.franquicias_api.id
}

output "api_url" {
  description = "URL publica de la API"
  value       = render_web_service.franquicias_api.url
}